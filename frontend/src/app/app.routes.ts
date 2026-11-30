import { Routes } from '@angular/router';

import { ClaimSubmission } from './pages/claim-submission/claim-submission';
import { ClaimTracker } from './pages/claim-tracker/claim-tracker';
import { DashboardComponent } from './pages/dashboard/dashboard';

export const routes: Routes = [
  {
    path: 'submit',
    component: ClaimSubmission
  },
  {
    path: 'tracker',
    component: ClaimTracker
  },
  {
    path: 'dashboard',
    component: DashboardComponent
  },
  {
    path: '',
    redirectTo: 'submit',
    pathMatch: 'full'
  }
];