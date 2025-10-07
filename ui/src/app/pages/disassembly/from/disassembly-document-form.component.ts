import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { RouterModule, ActivatedRoute, Router } from '@angular/router';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { AutoCompleteModule } from 'primeng/autocomplete';
import { TagModule } from 'primeng/tag';
import { DisassemblyDocumentService } from '../../service/disassembly-document.service';
import { DisassemblyDocumentDto, DisassemblyResultItemDto } from 'src/interfaces/disassembly-document.model';
import { DisassemblyResultItemFormComponent } from './disassembly-result-item-form.component';

@Component({
    standalone: true,
    selector: 'app-disassembly-document-form',
    templateUrl: './disassembly-document-form.component.html',
    styleUrls: ['./disassembly-document-form.component.css'],
    imports: [
        CommonModule,
        ReactiveFormsModule,
        RouterModule,
        InputTextModule,
        ButtonModule,
        AutoCompleteModule,
        TagModule,
        DisassemblyResultItemFormComponent
    ]
})
export class DisassemblyDocumentFormComponent implements OnInit {
    form!: FormGroup;
    id?: number;
    posted = false;

    warehouses = [
        { label: 'Склад №1', value: 1 },
        { label: 'Склад №2', value: 2 }
    ];
    filteredWarehouses: any[] = [];

    products: { label: string; value: number }[] = [
        { label: 'Товар A', value: 101 },
        { label: 'Товар B', value: 102 }
    ];
    filteredProducts: any[] = [];

    constructor(
        private fb: FormBuilder,
        private service: DisassemblyDocumentService,
        private route: ActivatedRoute,
        private router: Router
    ) {}

    ngOnInit(): void {
        this.id = Number(this.route.snapshot.paramMap.get('id'));
        this.initForm();

        if (this.id) {
            this.service.getById(this.id).subscribe(doc => {
                this.form.patchValue(doc);
                this.posted = doc.posted;
            });
        }
    }

    initForm(): void {
        this.form = this.fb.group({
            documentDate: [new Date(), Validators.required],
            documentNumber: ['', Validators.required],
            warehouseId: [null, Validators.required],
            sourceProductId: [null, Validators.required],
            sourceQuantity: [null, [Validators.required, Validators.min(0.01)]],
            posted: [false],
            results: [[]]
        });
    }

    filterWarehouses(event: any): void {
        const query = event.query.toLowerCase();
        this.filteredWarehouses = this.warehouses.filter(w =>
            w.label.toLowerCase().includes(query)
        );
    }

    filterProducts(event: any): void {
        const query = event.query.toLowerCase();
        this.filteredProducts = this.products.filter(p =>
            p.label.toLowerCase().includes(query)
        );
    }

    save(): void {
        const dto: DisassemblyDocumentDto = {
            ...this.form.value,
            warehouseId: this.form.value.warehouseId?.value,
            sourceProductId: this.form.value.sourceProductId?.value
        };
        if (this.id) {
            this.service.update(this.id, dto).subscribe(() => this.router.navigate(['/pages/disassembly']));
        } else {
            this.service.create(dto).subscribe(() => this.router.navigate(['/pages/disassembly']));
        }
    }

    post(): void {
        if (this.id) {
            this.service.post(this.id).subscribe(() => {
                this.posted = true;
                this.form.get('posted')?.setValue(true);
            });
        }
    }

    unpost(): void {
        if (this.id) {
            this.service.unpost(this.id).subscribe(() => {
                this.posted = false;
                this.form.get('posted')?.setValue(false);
            });
        }
    }

    cancel(): void {
        this.router.navigate(['/pages/disassembly']);
    }

    addResult(item: DisassemblyResultItemDto): void {
        const current = this.form.get('results')?.value || [];
        this.form.get('results')?.setValue([...current, item]);
    }

    getProductLabel(productId: number): string {
        return this.products.find(p => p.value === productId)?.label ?? `ID ${productId}`;
    }
}
