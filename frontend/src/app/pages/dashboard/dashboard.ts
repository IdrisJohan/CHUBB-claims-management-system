import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ClaimService } from '../../services/claim.service';
import { ChangeDetectorRef } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class DashboardComponent implements OnInit {

  get totalClaims(): number {
  return this.claims.length;
  }

  get approvedClaims(): number {
    return this.claims.filter(
      (c: any) => c.status === 'APPROVED'
    ).length;
  }

  get submittedClaims(): number {
    return this.claims.filter(
      (c: any) => c.status === 'SUBMITTED'
    ).length;
  }

  get rejectedClaims(): number {
    return this.claims.filter(
      (c: any) => c.status === 'REJECTED'
    ).length;
  }

  claims: any[] = [];

  constructor(
    private claimService: ClaimService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {

    this.claimService.getAllClaims().subscribe((data: any) => {

      console.log('API Response:', data);

      this.claims = data;

      this.cdr.detectChanges();

    });
  }
}