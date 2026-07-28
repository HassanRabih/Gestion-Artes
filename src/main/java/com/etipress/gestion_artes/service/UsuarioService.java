package com.etipress.gestion_artes.service;

import com.etipress.gestion_artes.dao.IDao;
import com.etipress.gestion_artes.dto.LoginRequestDTO;
import com.etipress.gestion_artes.dto.LoginResponseDTO;
import com.etipress.gestion_artes.dto.UsuarioDTO;
import com.etipress.gestion_artes.model.Rol;
import com.etipress.gestion_artes.model.Usuario;
import com.etipress.gestion_artes.repository.RolRepository;
import com.etipress.gestion_artes.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UsuarioService implements IDao<UsuarioDTO, Long> {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    @Override
    public List<UsuarioDTO> listar() {
        return usuarioRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<UsuarioDTO> buscarPorId(Long id) {
        return usuarioRepository.findById(id).map(this::toDTO);
    }

    @Override
    public Optional<UsuarioDTO> guardar(UsuarioDTO dto) {
        return rolRepository.findById(dto.getIdrol()).map(rol -> {
            Usuario usuario = toEntity(dto, rol);
            return toDTO(usuarioRepository.save(usuario));
        });
    }

    @Override
    public Optional<UsuarioDTO> actualizar(Long id, UsuarioDTO dto) {
        Optional<Usuario> existente = usuarioRepository.findById(id);
        Optional<Rol> rol = rolRepository.findById(dto.getIdrol());
        if (existente.isEmpty() || rol.isEmpty()) {
            return Optional.empty();
        }
        Usuario usuario = existente.get();
        usuario.setNombre(dto.getNombre());
        usuario.setCorreo(dto.getCorreo());
        usuario.setContrasena(dto.getContrasena());
        usuario.setTelefono(dto.getTelefono());
        usuario.setRol(rol.get());
        return Optional.of(toDTO(usuarioRepository.save(usuario)));
    }

    @Override
    public boolean eliminar(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<UsuarioDTO> buscarPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo).map(this::toDTO);
    }

    /**
     * Verifica las credenciales del usuario contra la base de datos.
     * Busca el usuario por correo y compara la contraseña directamente.
     *
     * @param request DTO con correo y contraseña del intento de login
     * @return LoginResponseDTO con success=true si las credenciales son correctas,
     *         success=false si el correo no existe o la contraseña no coincide
     */
    public LoginResponseDTO login(LoginRequestDTO request) {
        // Busca el usuario por correo en la base de datos
        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(request.getCorreo());

        // Si no existe el correo o la contraseña no coincide, retorna error
        if (usuarioOpt.isEmpty() ||
                !usuarioOpt.get().getContrasena().equals(request.getContrasena())) {
            return new LoginResponseDTO(false, "Error en la autenticación");
        }

        // Credenciales correctas
        return new LoginResponseDTO(true, "Autenticación satisfactoria");
    }

    private UsuarioDTO toDTO(Usuario u) {
        return new UsuarioDTO(
                u.getIdusuario(),
                u.getNombre(),
                u.getCorreo(),
                u.getContrasena(),
                u.getTelefono(),
                u.getRol() != null ? u.getRol().getIdrol() : null
        );
    }

    private Usuario toEntity(UsuarioDTO dto, Rol rol) {
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setCorreo(dto.getCorreo());
        u.setContrasena(dto.getContrasena());
        u.setTelefono(dto.getTelefono());
        u.setRol(rol);
        return u;
    }
}
