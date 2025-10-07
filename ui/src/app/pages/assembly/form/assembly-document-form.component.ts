import {Component, Input, OnInit} from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { RouterModule, ActivatedRoute, Router } from '@angular/router';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { AutoCompleteModule } from 'primeng/autocomplete';
import { TagModule } from 'primeng/tag';
import { AssemblyDocumentService } from '../../service/assembly-document.service';
import {
    AssemblyComponentItemDto,
    AssemblyDocumentDto,
    AssemblyResultItemDto
} from 'src/interfaces/assembly-document.model';
import { AssemblyComponentItemFormComponent } from './assembly-component-item-form.component';
import { AssemblyResultItemFormComponent } from './assembly-result-item-form.component';


@Component({
    standalone: true,
    selector: 'app-assembly-document-form',
    templateUrl: './assembly-document-form.component.html',
    styleUrls: ['./assembly-document-form.component.css'],
    imports: [
        CommonModule,
        ReactiveFormsModule,
        RouterModule,
        InputTextModule,
        ButtonModule,
        AutoCompleteModule,
        TagModule,
        AssemblyComponentItemFormComponent,
        AssemblyResultItemFormComponent
    ]
})
export class AssemblyDocumentFormComponent implements OnInit {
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

    constructor(
        private fb: FormBuilder,
        private service: AssemblyDocumentService,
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
            posted: [false],
            components: [[]],
            results: [[]]
        });
    }

    filterWarehouses(event: any): void {
        const query = event.query.toLowerCase();
        this.filteredWarehouses = this.warehouses.filter(w =>
            w.label.toLowerCase().includes(query)
        );
    }

    save(): void {
        const dto: AssemblyDocumentDto = {
            ...this.form.value,
            warehouseId: this.form.value.warehouseId?.value
        };
        if (this.id) {
            this.service.update(this.id, dto).subscribe(() => this.router.navigate(['/pages/assembly']));
        } else {
            this.service.create(dto).subscribe(() => this.router.navigate(['/pages/assembly']));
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
        this.router.navigate(['/pages/assembly']);
    }

    addComponent(item: AssemblyComponentItemDto): void {
        const current = this.form.get('components')?.value || [];
        this.form.get('components')?.setValue([...current, item]);
    }

    addResult(item: AssemblyResultItemDto): void {
        const current = this.form.get('results')?.value || [];
        this.form.get('results')?.setValue([...current, item]);
    }

    getProductLabel(productId: number): string {
        return this.products.find(p => p.value === productId)?.label ?? `ID ${productId}`;
    }

}
