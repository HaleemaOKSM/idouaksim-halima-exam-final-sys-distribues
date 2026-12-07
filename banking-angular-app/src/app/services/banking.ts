import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class Banking {

  private gateway = 'http://localhost:8888';

  constructor(private http: HttpClient) {}

  // Beneficiaries

  getBeneficiaries() {
    return this.http.get<any[]>(
      `${this.gateway}/beneficiary-service/query/beneficiaries/all`
    );
  }

  addBeneficiary(data: any) {
    return this.http.post(
      `${this.gateway}/beneficiary-service/commands/beneficiary/add`,
      data,
      { responseType: 'text' }
    );
  }

  updateBeneficiary(id: string, data: any) {
    return this.http.put(
      `${this.gateway}/beneficiary-service/commands/beneficiary/update/${id}`,
      data,
      { responseType: 'text' }
    );
  }

  deleteBeneficiary(id: string) {
    return this.http.delete(
      `${this.gateway}/beneficiary-service/commands/beneficiary/delete/${id}`,
      { responseType: 'text' }
    );
  }

  // Transfers

  getTransfers() {
    return this.http.get<any[]>(
      `${this.gateway}/transfer-service/query/transfers/all`
    );
  }

  addTransfer(data: any) {
    return this.http.post(
      `${this.gateway}/transfer-service/commands/transfer/add`,
      data,
      { responseType: 'text' }
    );
  }

  updateStatus(id: string, status: string) {
    return this.http.put(
      `${this.gateway}/transfer-service/commands/transfer/status/${id}`,
      { status: status },
      { responseType: 'text' }
    );
  }

  // Chatbot

  chat(query: string) {
    return this.http.get(
      `${this.gateway}/chat-bot-service/chat`,
      {
        params: { query: query },
        responseType: 'text'
      }
    );
  }
}
