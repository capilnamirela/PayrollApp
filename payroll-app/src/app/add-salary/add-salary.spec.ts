import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddSalary } from './add-salary';

describe('AddSalary', () => {
  let component: AddSalary;
  let fixture: ComponentFixture<AddSalary>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddSalary]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddSalary);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
