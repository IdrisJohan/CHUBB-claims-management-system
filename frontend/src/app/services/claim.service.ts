import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ClaimService {

  private apiUrl = 'http://localhost:8080/api/claims';

  constructor(private http: HttpClient) {}

  getAllClaims(): Observable<any> {
    return this.http.get(this.apiUrl);
  }

  getClaim(id: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/${id}`);
  }

  createClaim(claim: any): Observable<any> {
    return this.http.post(this.apiUrl, claim);
  }
}