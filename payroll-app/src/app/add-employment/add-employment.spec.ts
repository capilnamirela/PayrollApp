import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddEmployment } from './add-employment';

describe('AddEmployment', () => {
  let component: AddEmployment;
  let fixture: ComponentFixture<AddEmployment>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddEmployment]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddEmployment);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
