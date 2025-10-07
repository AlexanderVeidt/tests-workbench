import { Component, OnInit } from '@angular/core';
import { GoodsReceiptDocumentService } from '../../service/goods-receipt-document.service';
import { GoodsReceiptDocument } from '../../../../interfaces/goods-receipt-document.model';
import {FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {GoodsReceiptItem} from "../../../../interfaces/goods-receipt-item.model";
import {TableModule} from "primeng/table";
import {CommonModule} from "@angular/common";
import {TagModule} from "primeng/tag";
import {ButtonModule} from "primeng/button";
import {RouterModule} from "@angular/router";

@Component({
    selector: 'app-goods-receipt-document',
    standalone: true,
    imports:[
        ReactiveFormsModule,
        TableModule,
        CommonModule,
        TagModule,
        ButtonModule,
        RouterModule
    ],
    templateUrl: './goods-receipt-document-form.component.html',
    styleUrls: ['./goods-receipt-document-form.component.css']
})
export class GoodsReceiptDocumentFormComponent implements OnInit {
    documents: GoodsReceiptDocument[] = [];
    loading = false;
    form!: FormGroup;

    constructor(private documentService: GoodsReceiptDocumentService, private fb: FormBuilder) {}

    ngOnInit(): void {
        this.loadDocuments();
        this.form = this.fb.group({
            documentDate: [new Date(), Validators.required],
            documentNumber: [''],
            contractorId: [null],
            contractorName: [''],
            contractId: [null],
            contractName: [''],
            warehouseId: [null],
            warehouseName: [''],
            comment: [''],
            posted: [false],
            items: this.fb.array([])
        });

        this.addItem(); // стартовая строка
    }

    loadDocuments(): void {
        this.loading = true;
        this.documentService.getAll().subscribe({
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
        this.documentService.delete(id).subscribe(() => {
            this.documents = this.documents.filter(doc => doc.id !== id);
        });
    }



    get items(): FormArray {
        return this.form.get('items') as FormArray;
    }

    addItem(item?: GoodsReceiptItem): void {
        const group = this.fb.group({
            productId: [item?.productId ?? null, Validators.required],
            name: [item?.name ?? '', Validators.required],
            quantity: [item?.quantity ?? 0],
            price: [item?.price ?? 0],
            amount: [{ value: item?.amount ?? 0, disabled: true }]
        });

        this.items.push(group);
    }

    removeItem(index: number): void {
        this.items.removeAt(index);
    }

    submit(): void {
        if (this.form.valid) {
            const payload = this.form.getRawValue();
            console.log

        }
    }


}
