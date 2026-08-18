import os
import re

SERVICE_DIR = 'src/main/java/vallegrende/edu/pe/backend/service'
CONTROLLER_DIR = 'src/main/java/vallegrende/edu/pe/backend/rest'

for filename in os.listdir(SERVICE_DIR):
    if filename.startswith('Master') and filename.endswith('Service.java'):
        model_name = filename.replace('Service.java', '')
        with open(os.path.join(SERVICE_DIR, filename), 'r') as f:
            content = f.read()
        
        if 'public ' + model_name + ' create(' not in content:
            # Replace the closing brace with the new methods
            crud_methods = f"""
    public {model_name} create({model_name} entity) {{
        return repository.save(entity);
    }}

    public {model_name} update(Integer id, {model_name} entityDetails) {{
        return repository.findById(id).map(entity -> {{
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }}).orElseThrow(() -> new RuntimeException("Not found"));
    }}

    public void delete(Integer id) {{
        repository.deleteById(id);
    }}
}}"""
            content = re.sub(r'}\s*$', crud_methods, content)
            with open(os.path.join(SERVICE_DIR, filename), 'w') as f:
                f.write(content)

for filename in os.listdir(CONTROLLER_DIR):
    if filename.startswith('Master') and filename.endswith('Controller.java'):
        model_name = filename.replace('Controller.java', '')
        with open(os.path.join(CONTROLLER_DIR, filename), 'r') as f:
            content = f.read()
            
        if '@PostMapping' not in content:
            crud_methods = f"""
    @PostMapping
    public {model_name} create(@RequestBody {model_name} entity) {{
        return service.create(entity);
    }}

    @PutMapping("/{{id}}")
    public org.springframework.http.ResponseEntity<{model_name}> update(@PathVariable Integer id, @RequestBody {model_name} entityDetails) {{
        try {{
            return org.springframework.http.ResponseEntity.ok(service.update(id, entityDetails));
        }} catch (RuntimeException e) {{
            return org.springframework.http.ResponseEntity.notFound().build();
        }}
    }}

    @DeleteMapping("/{{id}}")
    public org.springframework.http.ResponseEntity<Void> delete(@PathVariable Integer id) {{
        service.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build();
    }}
}}"""
            content = re.sub(r'}\s*$', crud_methods, content)
            with open(os.path.join(CONTROLLER_DIR, filename), 'w') as f:
                f.write(content)

print("Done generating CRUD for Master tables.")
