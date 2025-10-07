import { Component, OnInit } from '@angular/core';
import { InternalTransferDocumentService } from '../service/internal-transfer-document.service';
import { InternalTransferDocumentDto } from 'src/interfaces/internal-transfer-document.model';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { TagModule } from 'primeng/tag';
import { RouterModule } from '@angular/router';

@Component({
    standalone: true,
    selector: 'app-internal-transfer-document',
    templateUrl: './internal-transfer-document.component.html',
    styleUrls: ['./internal-transfer-document.component.css'],
    imports: [
        CommonModule,
        TableModule,
        ButtonModule,
        TagModule,
        RouterModule
    ]
})
export class InternalTransferDocumentComponent implements OnInit {
    documents: InternalTransferDocumentDto[] = [];
    loading = false;

    constructor(
        private service: InternalTransferDocumentService
    ) {}

    ngOnInit(): void {
        this.loadDocuments();
    }

    loadDocuments(): void {
        this.loading = true;
        this.service.getAll().subscribe({
            next: (data) => {
                this.documents = data;
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    delete(id: number): void {
        if (!confirm('Удалить документ?')) return;
        this.service.delete(id).subscribe(() => {
            this.documents = this.documents.filter(doc => doc.id !== id);
        });
    }

    post(id: number): void {
        this.service.post(id).subscribe(() => this.loadDocuments());
    }

    unpost(id: number): void {
        this.service.unpost(id).subscribe(() => this.loadDocuments());
    }
}
