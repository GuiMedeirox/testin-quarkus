export interface CandidateApplicationRequest {
  jobId: number;
  name: string;
  email: string;
  githubUrl?: string;
  coverLetter: string;
}

export interface CandidateApplication extends CandidateApplicationRequest {
  id: number;
  appliedAt: string;
}
