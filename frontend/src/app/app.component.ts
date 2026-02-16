import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

import {
  CandidateApplication,
  CandidateApplicationRequest,
} from './core/models/candidate-application.model';
import { JobPosting } from './core/models/job-posting.model';
import { CareersApiService } from './core/services/careers-api.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent implements OnInit {
  jobs: JobPosting[] = [];
  candidates: CandidateApplication[] = [];
  loadingJobs = true;
  loadingCandidates = true;
  submitting = false;
  submitMessage = '';
  submitError = '';

  readonly applicationForm: FormGroup;

  constructor(
    private readonly fb: FormBuilder,
    private readonly careersApiService: CareersApiService
  ) {
    this.applicationForm = this.fb.group({
      jobId: [null, [Validators.required]],
      name: ['', [Validators.required, Validators.maxLength(120)]],
      email: ['', [Validators.required, Validators.email]],
      githubUrl: ['', [Validators.maxLength(200)]],
      coverLetter: [
        '',
        [Validators.required, Validators.minLength(30), Validators.maxLength(1200)],
      ],
    });
  }

  ngOnInit(): void {
    this.loadJobs();
    this.loadCandidates();
  }

  onSubmit(): void {
    this.submitMessage = '';
    this.submitError = '';

    if (this.applicationForm.invalid) {
      this.applicationForm.markAllAsTouched();
      return;
    }

    this.submitting = true;
    const formValue = this.applicationForm.value;
    const payload: CandidateApplicationRequest = {
      jobId: Number(formValue.jobId),
      name: formValue.name.trim(),
      email: formValue.email.trim(),
      githubUrl: formValue.githubUrl ? formValue.githubUrl.trim() : '',
      coverLetter: formValue.coverLetter.trim(),
    };

    this.careersApiService.createCandidate(payload).subscribe({
      next: (candidate) => {
        this.candidates = [candidate, ...this.candidates];
        this.submitMessage = 'Candidatura enviada com sucesso.';
        this.submitting = false;
        this.applicationForm.patchValue({
          name: '',
          email: '',
          githubUrl: '',
          coverLetter: '',
        });
        this.applicationForm.markAsPristine();
      },
      error: () => {
        this.submitError =
          'Nao foi possivel enviar sua candidatura. Verifique se o backend Quarkus esta ativo.';
        this.submitting = false;
      },
    });
  }

  trackByJobId(_: number, job: JobPosting): number {
    return job.id;
  }

  private loadJobs(): void {
    this.loadingJobs = true;

    this.careersApiService.listJobs().subscribe({
      next: (jobs) => {
        this.jobs = jobs;
        this.loadingJobs = false;

        if (jobs.length > 0 && !this.applicationForm.value.jobId) {
          this.applicationForm.patchValue({ jobId: jobs[0].id });
        }
      },
      error: () => {
        this.loadingJobs = false;
      },
    });
  }

  private loadCandidates(): void {
    this.loadingCandidates = true;

    this.careersApiService.listCandidates().subscribe({
      next: (candidates) => {
        this.candidates = candidates;
        this.loadingCandidates = false;
      },
      error: () => {
        this.loadingCandidates = false;
      },
    });
  }
}
