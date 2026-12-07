import { Routes } from '@angular/router';

import { Beneficiaries } from './beneficiaries/beneficiaries';
import { Transfers } from './transfers/transfers';
import { Chatbot } from './chatbot/chatbot';

export const routes: Routes = [

  {
    path: '',
    redirectTo: 'beneficiaries',
    pathMatch: 'full'
  },

  {
    path: 'beneficiaries',
    component: Beneficiaries
  },

  {
    path: 'transfers',
    component: Transfers
  },

  {
    path: 'chatbot',
    component: Chatbot
  },

  {
    path: '**',
    redirectTo: 'beneficiaries'
  }
];
