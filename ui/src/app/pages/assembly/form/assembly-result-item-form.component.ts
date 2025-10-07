import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AutoCompleteModule } from 'primeng/autocomplete';
import { InputNumberModule } from 'primeng/inputnumber';
import { ButtonModule } from 'primeng/button';
import {AssemblyComponentItemDto, AssemblyResultItemDto} from 'src/interfaces/assembly-document.model';

@Component({
    standalone: true,
    selector: 'app-assembly-result-item-form',
    templateUrl: './assembly-component-item-form.component.html',
    styleUrls: ['./assembly-component-item-form.component.css'],
    imports: [
        CommonModule,
        ReactiveFormsModule,
        AutoCompleteModule,
        InputNumberModule,
        ButtonModule
    ]
})
export class AssemblyResultItemFormComponent {
    @Input() products: { label: string; value: number }[] = [];
    @Output() itemAdded = new EventEmitter<AssemblyResultItemDto>();

    form: FormGroup;
    filteredProducts: any[] = [];

    constructor(private fb: FormBuilder) {
        this.form = this.fb.group({
            productId: [null, Validators.required],
            quantity: [null, [Validators.required, Validators.min(0.01)]]
        });
    }

    filterProducts(event: any): void {
        const query = event.query.toLowerCase();
        this.filteredProducts = this.products.filter(p =>
            p.label.toLowerCase().includes(query)
        );
    }

    submit(): void {
        if (this.form.valid) {
            this.itemAdded.emit(this.form.value);
            this.form.reset();
        }
    }

}
