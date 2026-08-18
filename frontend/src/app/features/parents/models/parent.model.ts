export interface Parent {
  id?: number;
  userId: number;
  dni: string;
  occupation?: string;
  workplace?: string;
  relationshipId: number;
  emergencyContact?: string;
  emergencyPhone?: string;
  notes?: string;
}
