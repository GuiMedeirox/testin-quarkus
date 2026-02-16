import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

import { environment } from '../../../environments/environment';
import {
  CandidateApplication,
  CandidateApplicationRequest,
} from '../models/candidate-application.model';
import { JobPosting } from '../models/job-posting.model';

@Injectable({
  providedIn: 'root',
})
export class CareersApiService {
  private readonly baseUrl = environment.apiBaseUrl;

  constructor(private readonly http: HttpClient) {}

  listJobs(): Observable<JobPosting[]> {
    return this.http.get<JobPosting[]>(`${this.baseUrl}/jobs`);
  }

  listCandidates(): Observable<CandidateApplication[]> {
    return this.http.get<CandidateApplication[]>(`${this.baseUrl}/candidates`);
  }

  createCandidate(
    payload: CandidateApplicationRequest
  ): Observable<CandidateApplication> {
    return this.http.post<CandidateApplication>(
      `${this.baseUrl}/candidates`,
      payload
    );
  }
}
