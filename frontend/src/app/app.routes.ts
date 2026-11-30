import { Routes } from '@angular/router';

import { ClaimSubmission } from './pages/claim-submission/claim-submission';
import { ClaimTracker } from './pages/claim-tracker/claim-tracker';
import { Dashboard } from './pages/dashboard/dashboard';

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
    component: Dashboard
  },
  {
    path: '',
    redirectTo: 'submit',
    pathMatch: 'full'
  }
];