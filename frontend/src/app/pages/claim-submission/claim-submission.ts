import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ClaimService } from '../../services/claim.service';

@Component({
  selector: 'app-claim-submission',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './claim-submission.html',
  styleUrl: './claim-submission.css'
})
export class ClaimSubmission {

  claim = {
    claimNumber: '',
    claimantName: '',
    claimantEmail: '',
    description: ''
  };

  constructor(private claimService: ClaimService) {}

  submitClaim(): void {

    this.claimService.createClaim(this.claim)
      .subscribe({
        next: (response) => {
          console.log('Claim created:', response);

          alert('Claim submitted successfully!');

          this.claim = {
            claimNumber: '',
            claimantName: '',
            claimantEmail: '',
            description: ''
          };
        },
        error: (error) => {
          console.error(error);
          alert('Failed to submit claim');
        }
      });
  }
}