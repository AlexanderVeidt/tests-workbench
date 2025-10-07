import { Component, OnInit } from '@angular/core';
import { GoodsReceiptDocumentService } from '../../service/goods-receipt-document.service';
import { GoodsReceiptDocument } from '../../../../interfaces/goods-receipt-document.model';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { TagModule } from 'primeng/tag';
import { ButtonModule } from 'primeng/button';
import { ReactiveFormsModule } from '@angular/forms';
import {RouterModule} from "@angular/router";


@Component({
    selector: 'app-goods-receipt-document',
    standalone: true,
    imports: [
        RouterModule,
        CommonModule,
        TableModule,
        TagModule,
        ButtonModule,
        ReactiveFormsModule
    ],
    templateUrl: './goods-receipt-document.component.html',
    styleUrls: ['./goods-receipt-document.component.css']
})
export class GoodsReceiptDocumentComponent implements OnInit {
    documents: GoodsReceiptDocument[] = [];
    loading = false;

    constructor(private service: GoodsReceiptDocumentService) {}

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

    deleteDocument(id: number): void {
        if (!confirm('Удалить документ?')) return;
        this.service.delete(id).subscribe(() => {
            this.documents = this.documents.filter(doc => doc.id !== id);
        });
    }
}
