import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ClaimService } from '../../services/claim.service';

@Component({
  selector: 'app-claim-tracker',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './claim-tracker.html',
  styleUrl: './claim-tracker.css'
})
export class ClaimTracker {

  claimId = '';

  claim: any = null;

  constructor(private claimService: ClaimService) {}

  searchClaim(): void {

    this.claimService.getClaim(Number(this.claimId))
      .subscribe({
        next: (data) => {
          this.claim = data;
        },
        error: () => {
          alert('Claim not found');
        }
      });
  }
}