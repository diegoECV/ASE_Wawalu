export interface Program {
  id?: number;
  name: string;
  description?: string;
  ageRange?: string;
  capacity?: number;
  price?: number;
  durationMonths?: number;
  schedule?: string;
  requirements?: string;
  active?: boolean;
}
