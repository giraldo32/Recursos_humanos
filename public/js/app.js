// ========================================
// Estado de la Aplicación
// ========================================
let funcionarios = [];
let funcionarioToDelete = null;
let currentFilter = 'all';

// ========================================
// Inicialización
// ========================================
document.addEventListener('DOMContentLoaded', () => {
    loadFuncionarios();
    setupEventListeners();
});

function setupEventListeners() {
    // Búsqueda
    document.getElementById('searchInput').addEventListener('input', filterTable);
    
    // Filtros
    document.querySelectorAll('.filter-btn').forEach(btn => {
        btn.addEventListener('click', (e) => {
            document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
            e.target.classList.add('active');
            currentFilter = e.target.dataset.filter;
            filterTable();
        });
    });
}

// ========================================
// API Calls
// ========================================
async function loadFuncionarios() {
    try {
        const response = await fetch('/api/funcionarios');
        funcionarios = await response.json();
        renderTable();
        updateStats();
    } catch (error) {
        console.error('Error cargando funcionarios:', error);
        showToast('Error al cargar los funcionarios', 'error');
    }
}

async function saveFuncionario(event) {
    event.preventDefault();
    
    const id = document.getElementById('funcionarioId').value;
    const funcionario = {
        tipo_documento_id: parseInt(document.getElementById('tipoDocumento').value),
        numero_documento: document.getElementById('numeroDocumento').value,
        nombres: document.getElementById('nombres').value,
        apellidos: document.getElementById('apellidos').value,
        estado_civil_id: parseInt(document.getElementById('estadoCivil').value),
        sexo: document.getElementById('sexo').value,
        direccion: document.getElementById('direccion').value || '',
        telefono: document.getElementById('telefono').value || '',
        email: document.getElementById('email').value || '',
        fecha_nacimiento: document.getElementById('fechaNacimiento').value || null
    };
    
    try {
        let response;
        if (id) {
            // Editar
            funcionario.id = parseInt(id);
            response = await fetch(`/api/funcionarios/${id}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(funcionario)
            });
        } else {
            // Crear
            response = await fetch('/api/funcionarios', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(funcionario)
            });
        }
        
        if (response.ok) {
            showToast(id ? 'Funcionario actualizado exitosamente' : 'Funcionario creado exitosamente', 'success');
            closeModal();
            loadFuncionarios();
        } else {
            showToast('Error al guardar el funcionario', 'error');
        }
    } catch (error) {
        console.error('Error:', error);
        showToast('Error al guardar el funcionario', 'error');
    }
}

async function confirmDelete() {
    if (!funcionarioToDelete) return;
    
    try {
        const response = await fetch(`/api/funcionarios/${funcionarioToDelete}`, {
            method: 'DELETE'
        });
        
        if (response.ok) {
            showToast('Funcionario eliminado exitosamente', 'success');
            closeDeleteModal();
            loadFuncionarios();
        } else {
            showToast('Error al eliminar el funcionario', 'error');
        }
    } catch (error) {
        console.error('Error:', error);
        showToast('Error al eliminar el funcionario', 'error');
    }
}

// ========================================
// Renderizado de Tabla
// ========================================
function renderTable() {
    const tbody = document.getElementById('funcionariosTableBody');
    const emptyState = document.getElementById('emptyState');
    const tableWrapper = document.querySelector('.table-wrapper');
    
    if (funcionarios.length === 0) {
        emptyState.style.display = 'block';
        tableWrapper.style.display = 'none';
        return;
    }
    
    emptyState.style.display = 'none';
    tableWrapper.style.display = 'block';
    
    tbody.innerHTML = '';
    
    funcionarios.forEach(funcionario => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${funcionario.id}</td>
            <td>${funcionario.numero_documento}</td>
            <td>${funcionario.nombres}</td>
            <td>${funcionario.apellidos}</td>
            <td>
                <span class="badge ${funcionario.sexo === 'M' ? 'badge-male' : 'badge-female'}">
                    <i class="fas fa-${funcionario.sexo === 'M' ? 'mars' : 'venus'}"></i>
                    ${funcionario.sexo === 'M' ? 'Masculino' : 'Femenino'}
                </span>
            </td>
            <td>${funcionario.email || '-'}</td>
            <td>${funcionario.telefono || '-'}</td>
            <td>${calcularEdad(funcionario.fecha_nacimiento)} años</td>
            <td>
                <div class="action-buttons">
                    <button class="btn-icon btn-edit" onclick="editFuncionario(${funcionario.id})" title="Editar">
                        <i class="fas fa-edit"></i>
                    </button>
                    <button class="btn-icon btn-delete" onclick="deleteFuncionario(${funcionario.id})" title="Eliminar">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

// ========================================
// Filtrado de Tabla
// ========================================
function filterTable() {
    const searchTerm = document.getElementById('searchInput').value.toLowerCase();
    
    let filteredData = funcionarios;
    
    // Filtrar por sexo
    if (currentFilter !== 'all') {
        filteredData = filteredData.filter(f => f.sexo === currentFilter);
    }
    
    // Filtrar por búsqueda
    if (searchTerm) {
        filteredData = filteredData.filter(f => 
            f.nombres.toLowerCase().includes(searchTerm) ||
            f.apellidos.toLowerCase().includes(searchTerm) ||
            f.numero_documento.includes(searchTerm) ||
            (f.email && f.email.toLowerCase().includes(searchTerm))
        );
    }
    
    // Renderizar tabla filtrada temporalmente
    const tbody = document.getElementById('funcionariosTableBody');
    const emptyState = document.getElementById('emptyState');
    const tableWrapper = document.querySelector('.table-wrapper');
    
    if (filteredData.length === 0) {
        emptyState.style.display = 'block';
        tableWrapper.style.display = 'none';
        return;
    }
    
    emptyState.style.display = 'none';
    tableWrapper.style.display = 'block';
    
    tbody.innerHTML = '';
    
    filteredData.forEach(funcionario => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${funcionario.id}</td>
            <td>${funcionario.numero_documento}</td>
            <td>${funcionario.nombres}</td>
            <td>${funcionario.apellidos}</td>
            <td>
                <span class="badge ${funcionario.sexo === 'M' ? 'badge-male' : 'badge-female'}">
                    <i class="fas fa-${funcionario.sexo === 'M' ? 'mars' : 'venus'}"></i>
                    ${funcionario.sexo === 'M' ? 'Masculino' : 'Femenino'}
                </span>
            </td>
            <td>${funcionario.email || '-'}</td>
            <td>${funcionario.telefono || '-'}</td>
            <td>${calcularEdad(funcionario.fecha_nacimiento)} años</td>
            <td>
                <div class="action-buttons">
                    <button class="btn-icon btn-edit" onclick="editFuncionario(${funcionario.id})" title="Editar">
                        <i class="fas fa-edit"></i>
                    </button>
                    <button class="btn-icon btn-delete" onclick="deleteFuncionario(${funcionario.id})" title="Eliminar">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

// ========================================
// Estadísticas
// ========================================
function updateStats() {
    const total = funcionarios.length;
    const hombres = funcionarios.filter(f => f.sexo === 'M').length;
    const mujeres = funcionarios.filter(f => f.sexo === 'F').length;
    
    const edades = funcionarios
        .filter(f => f.fecha_nacimiento)
        .map(f => calcularEdad(f.fecha_nacimiento));
    const promedioEdad = edades.length > 0 
        ? Math.round(edades.reduce((a, b) => a + b, 0) / edades.length) 
        : 0;
    
    document.getElementById('totalFuncionarios').textContent = total;
    document.getElementById('statTotal').textContent = total;
    document.getElementById('statHombres').textContent = hombres;
    document.getElementById('statMujeres').textContent = mujeres;
    document.getElementById('statPromedio').textContent = promedioEdad;
}

// ========================================
// Modal Functions
// ========================================
function openCreateModal() {
    document.getElementById('modalTitle').innerHTML = '<i class="fas fa-user-plus"></i> Nuevo Funcionario';
    document.getElementById('funcionarioForm').reset();
    document.getElementById('funcionarioId').value = '';
    document.getElementById('funcionarioModal').classList.add('show');
}

function editFuncionario(id) {
    const funcionario = funcionarios.find(f => f.id === id);
    if (!funcionario) return;
    
    document.getElementById('modalTitle').innerHTML = '<i class="fas fa-user-edit"></i> Editar Funcionario';
    document.getElementById('funcionarioId').value = funcionario.id;
    document.getElementById('tipoDocumento').value = funcionario.tipo_documento_id;
    document.getElementById('numeroDocumento').value = funcionario.numero_documento;
    document.getElementById('nombres').value = funcionario.nombres;
    document.getElementById('apellidos').value = funcionario.apellidos;
    document.getElementById('estadoCivil').value = funcionario.estado_civil_id;
    document.getElementById('sexo').value = funcionario.sexo;
    document.getElementById('direccion').value = funcionario.direccion || '';
    document.getElementById('telefono').value = funcionario.telefono || '';
    document.getElementById('email').value = funcionario.email || '';
    document.getElementById('fechaNacimiento').value = funcionario.fecha_nacimiento || '';
    
    document.getElementById('funcionarioModal').classList.add('show');
}

function closeModal() {
    document.getElementById('funcionarioModal').classList.remove('show');
}

function deleteFuncionario(id) {
    const funcionario = funcionarios.find(f => f.id === id);
    if (!funcionario) return;
    
    funcionarioToDelete = id;
    document.getElementById('deleteConfirmText').textContent = 
        `${funcionario.nombres} ${funcionario.apellidos} (${funcionario.numero_documento})`;
    document.getElementById('deleteModal').classList.add('show');
}

function closeDeleteModal() {
    funcionarioToDelete = null;
    document.getElementById('deleteModal').classList.remove('show');
}

// Cerrar modales al hacer clic fuera
window.onclick = function(event) {
    const modals = document.querySelectorAll('.modal');
    modals.forEach(modal => {
        if (event.target === modal) {
            modal.classList.remove('show');
        }
    });
}

// ========================================
// Utility Functions
// ========================================
function calcularEdad(fechaNacimiento) {
    if (!fechaNacimiento) return 0;
    const hoy = new Date();
    const nacimiento = new Date(fechaNacimiento);
    let edad = hoy.getFullYear() - nacimiento.getFullYear();
    const mes = hoy.getMonth() - nacimiento.getMonth();
    if (mes < 0 || (mes === 0 && hoy.getDate() < nacimiento.getDate())) {
        edad--;
    }
    return edad;
}

function showToast(message, type = 'success') {
    const toast = document.getElementById('toast');
    const toastMessage = toast.querySelector('.toast-message');
    const toastIcon = toast.querySelector('.toast-icon');
    
    // Remove all type classes
    toast.classList.remove('success', 'error', 'warning', 'info');
    
    // Add the appropriate type class
    toast.classList.add(type);
    
    // Update icon
    let iconClass = 'fa-check-circle';
    if (type === 'error') iconClass = 'fa-times-circle';
    if (type === 'warning') iconClass = 'fa-exclamation-triangle';
    if (type === 'info') iconClass = 'fa-info-circle';
    
    toastIcon.className = `toast-icon fas ${iconClass}`;
    toastMessage.textContent = message;
    
    toast.classList.add('show');
    
    setTimeout(() => {
        toast.classList.remove('show');
    }, 3000);
}

function refreshTable() {
    const btn = event.target.closest('.btn-icon');
    btn.style.transform = 'rotate(360deg)';
    setTimeout(() => {
        btn.style.transform = '';
    }, 500);
    loadFuncionarios();
    showToast('Tabla actualizada', 'info');
}
