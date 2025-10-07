import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {AssemblyDocumentDto} from 'src/interfaces/assembly-document.model';
import {Observable} from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class AssemblyDocumentService {

    private readonly baseUrl = '/api/goods-receipt-documents';
    constructor(private http: HttpClient) {}


    create(dto: AssemblyDocumentDto): Observable<AssemblyDocumentDto> {
        return this.http.post<AssemblyDocumentDto>(this.baseUrl, dto);
    }

    update(id: number, dto: AssemblyDocumentDto): Observable<AssemblyDocumentDto> {
        return this.http.put<AssemblyDocumentDto>(`${this.baseUrl}/${id}`, dto);
    }

    delete(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }

    getById(id: number): Observable<AssemblyDocumentDto> {
        return this.http.get<AssemblyDocumentDto>(`${this.baseUrl}/${id}`);
    }

    getAll(): Observable<AssemblyDocumentDto[]> {
        return this.http.get<AssemblyDocumentDto[]>(this.baseUrl);
    }

    post(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/post`, {});
    }

    unpost(id: number): Observable<void> {
        return this.http.post<void>(`${this.baseUrl}/${id}/unpost`, {});
    }
}
