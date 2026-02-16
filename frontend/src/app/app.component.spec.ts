import { TestBed } from '@angular/core/testing';
import { ReactiveFormsModule } from '@angular/forms';
import { of } from 'rxjs';

import { AppComponent } from './app.component';
import { CareersApiService } from './core/services/careers-api.service';

describe('AppComponent', () => {
  const careersApiServiceMock = {
    listJobs: () =>
      of([
        {
          id: 1,
          title: 'Desenvolvedor Full Stack Java + Angular',
          location: 'Remoto/Brasil',
          seniority: 'Pleno',
          stack: ['Java 11+', 'Quarkus', 'Angular 12', 'Git'],
          summary: 'Descricao da vaga',
        },
      ]),
    listCandidates: () => of([]),
    createCandidate: () =>
      of({
        id: 1,
        jobId: 1,
        name: 'Guilherme',
        email: 'guilherme@vetta.dev',
        coverLetter: 'Tenho experiencia com Java e Angular.',
        githubUrl: '',
        appliedAt: '2026-01-01T10:00:00Z',
      }),
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        ReactiveFormsModule
      ],
      declarations: [
        AppComponent
      ],
      providers: [
        { provide: CareersApiService, useValue: careersApiServiceMock }
      ]
    }).compileComponents();
  });

  it('should create the app', () => {
    const fixture = TestBed.createComponent(AppComponent);
    const app = fixture.componentInstance;
    expect(app).toBeTruthy();
  });

  it('should render page heading', () => {
    const fixture = TestBed.createComponent(AppComponent);
    fixture.detectChanges();
    const compiled = fixture.nativeElement as HTMLElement;
    expect(compiled.querySelector('h1')?.textContent).toContain('Vetta Careers Portal');
  });
});
