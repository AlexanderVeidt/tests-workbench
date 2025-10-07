import { Component, EventEmitter, Input, Output } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AutoCompleteModule } from 'primeng/autocomplete';
import { InputNumberModule } from 'primeng/inputnumber';
import { ButtonModule } from 'primeng/button';
import { DisassemblyResultItemDto } from 'src/interfaces/disassembly-document.model';

@Component({
    standalone: true,
    selector: 'app-disassembly-result-item-form',
    templateUrl: './disassembly-result-item-form.component.html',
    styleUrls: ['./disassembly-result-item-form.component.css'],
    imports: [
        CommonModule,
        ReactiveFormsModule,
        AutoCompleteModule,
        InputNumberModule,
        ButtonModule
    ]
})
export class DisassemblyResultItemFormComponent {
    @Input() products: { label: string; value: number }[] = [];
    @Output() itemAdded = new EventEmitter<DisassemblyResultItemDto>();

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
