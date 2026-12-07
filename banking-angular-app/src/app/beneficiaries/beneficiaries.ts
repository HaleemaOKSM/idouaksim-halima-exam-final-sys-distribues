import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Banking } from '../services/banking';

@Component({
  selector: 'app-beneficiaries',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './beneficiaries.html'
})
export class Beneficiaries implements OnInit {

  beneficiaries: any[] = [];

  beneficiary = {
    firstName: '',
    lastName: '',
    rib: '',
    type: 'PHYSIQUE'
  };

  editingId: string | null = null;

  constructor(private service: BankingService) {}

  ngOnInit() {
    this.loadBeneficiaries();
  }

  loadBeneficiaries() {
    this.service.getBeneficiaries().subscribe({
      next: data => this.beneficiaries = data,
      error: err => console.log(err)
    });
  }

  save() {
    const request = this.editingId
      ? this.service.updateBeneficiary(
        this.editingId, this.beneficiary
      )
      : this.service.addBeneficiary(this.beneficiary);

    request.subscribe({
      next: () => {
        alert('Opération réussie');
        this.reset();
        setTimeout(() => this.loadBeneficiaries(), 700);
      },
      error: err => alert(
        err.error?.message || err.error || 'Erreur'
      )
    });
  }

  edit(b: any) {
    this.editingId = b.id;

    this.beneficiary = {
      firstName: b.firstName,
      lastName: b.lastName,
      rib: b.rib,
      type: b.type
    };
  }

  delete(id: string) {
    if (confirm('Supprimer ce bénéficiaire ?')) {
      this.service.deleteBeneficiary(id).subscribe({
        next: () =>
          setTimeout(() => this.loadBeneficiaries(), 700),
        error: err => alert('Erreur de suppression')
      });
    }
  }

  reset() {
    this.editingId = null;
    this.beneficiary = {
      firstName: '',
      lastName: '',
      rib: '',
      type: 'PHYSIQUE'
    };
  }
}
