import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Banking } from '../services/banking';

@Component({
  selector: 'app-transfers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './transfers.html'
})
export class Transfers implements OnInit {

  transfers: any[] = [];
  beneficiaries: any[] = [];

  transfer = {
    beneficiaryId: '',
    sourceRib: '',
    amount: 0,
    description: '',
    type: 'NORMAL'
  };

  constructor(private service: Banking) {}

  ngOnInit() {
    this.loadTransfers();

    this.service.getBeneficiaries().subscribe({
      next: data => this.beneficiaries = data,
      error: err => console.log(err)
    });
  }

  loadTransfers() {
    this.service.getTransfers().subscribe({
      next: data => this.transfers = data,
      error: err => console.log(err)
    });
  }

  addTransfer() {
    this.service.addTransfer(this.transfer).subscribe({
      next: () => {
        alert('Virement créé');

        this.transfer = {
          beneficiaryId: '',
          sourceRib: '',
          amount: 0,
          description: '',
          type: 'NORMAL'
        };

        setTimeout(() => this.loadTransfers(), 700);
      },
      error: err => alert(
        err.error?.message || err.error || 'Erreur'
      )
    });
  }

  updateStatus(id: string, status: string) {
    this.service.updateStatus(id, status).subscribe({
      next: () => {
        alert('État modifié');
        setTimeout(() => this.loadTransfers(), 700);
      },
      error: err => alert(
        err.error?.message || err.error || 'Erreur'
      )
    });
  }

  beneficiaryName(id: string): string {
    const b = this.beneficiaries.find(x => x.id === id);

    return b
      ? `${b.firstName} ${b.lastName}`
      : id;
  }
}
