import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AbstractControl } from '@angular/forms';


@Component({
  selector: 'form-error',
  standalone: true,
  imports: [CommonModule],
  template: `
    @if (control && control.touched && control.errors) {

      <div class="error-message">

        @if (control.errors['required']) {
          <span>This field is required.</span>
        }

        @if (control.errors['minlength']) {
          <span>Minimum length is {{ control.errors['minlength'].requiredLength }}</span>
        }

        @if (control.errors['maxlength']) {
          <span>Maximum length is {{ control.errors['maxlength'].requiredLength }}</span>
        }

        @if (control.errors['exactLength']) {
          <span>Length must be {{ control.errors['exactLength'] }}</span>
        }

        @if (control.errors['min']) {
          <span>Value must be ≥ {{ control.errors['min'].min }}</span>
        }

      </div>
    }
  `
})
export class FormErrorComponent {
  @Input() control!: AbstractControl | null;
}
