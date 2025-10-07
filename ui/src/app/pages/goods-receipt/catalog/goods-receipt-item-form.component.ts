import { Component, Input, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { GoodsReceiptItem } from '../../../../interfaces/goods-receipt-item.model';
import {RouterModule} from "@angular/router";
import {ButtonModule} from "primeng/button";
import {TagModule} from "primeng/tag";
import {TableModule} from "primeng/table";
import {CommonModule} from "@angular/common";

@Component({
    selector: 'app-goods-receipt-item-form',
    standalone: true,
    imports: [
        CommonModule,
        TableModule,
        TagModule,
        ButtonModule,
        RouterModule
    ],
    templateUrl: './goods-receipt-item-form.component.html',
    styleUrls: ['./goods-receipt-item-form.component.css']
})
export class GoodsReceiptItemFormComponent {
    @Input() form!: FormGroup;

    ngOnInit(): void {
        this.form.valueChanges.subscribe(() => {
            const quantity = this.form.get('quantity')?.value || 0;
            const price = this.form.get('price')?.value || 0;
            this.form.get('amount')?.setValue(quantity * price, { emitEvent: false });
        });
    }

    get value(): GoodsReceiptItem {
        return this.form.getRawValue();
    }
}

