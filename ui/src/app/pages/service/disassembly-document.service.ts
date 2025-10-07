import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { DisassemblyDocumentDto } from 'src/interfaces/disassembly-document.model';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class DisassemblyDocumentService {
    private readonly baseUrl = '/api/disassembly-documents';

    constructor(private http: HttpClient) {}

    getAll(): Observable<DisassemblyDocumentDto[]> {
        return this.http.get<DisassemblyDocumentDto[]>(this.baseUrl);
    }

    getById(id: number): Observable<DisassemblyDocumentDto> {
        return this.http.get<DisassemblyDocumentDto>(`${this.baseUrl}/${id}`);
    }

    create(dto: DisassemblyDocumentDto): Observable<DisassemblyDocumentDto> {
        return this.http.post<DisassemblyDocumentDto>(this.baseUrl, dto);
    }

    update(id: number, dto: DisassemblyDocumentDto): Observable<DisassemblyDocumentDto> {
        return this.http.put<DisassemblyDocumentDto>(`${this.baseUrl}/${id}`, dto);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }

    post(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/post`, {});
    }

    unpost(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/unpost`, {});
    }
}
