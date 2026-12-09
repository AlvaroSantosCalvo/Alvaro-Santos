import sys
import pygame
from settings import Settings
from ship import Ship

class AlienInvasion:
    """Clase general para gestionar lo recursos y el juego."""
    
    def __init__(self):
        """Inicializa el juego y crea recursos."""
        pygame.init()
        self.clock = pygame.time.Clock()
        self.settings = Settings()
        
        self.screen = pygame.display.set_mode((self.settings.screen_width, self.settings.screen_heigth))
        pygame.display.set_caption("Alien Invasion")
        self.ship = Ship(self)

    def run_game(self):
        """Inicializa bucle principal para el juego."""
        while True:
            # Busca eventos de teclado y ratón.
            self._check_events()
            # Redibuja todos los elementos de la pantalla 
            self._update_screen()
            # Establece el número de ciclos por segundo de redibujado y eventos
            self.clock.tick(60)
            #
            self.ship.update()
    
    def _check_events(self):
        """Responde a pulsaciones de teclas y eventos de ratón."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                sys.exit()
                
            # Mueve la nave a la derecha.
            elif event.type == pygame.KEYDOWN:
                
                if event.key == pygame.K_RIGHT:
                    self.ship.moving_right = True
                if event.key == pygame.K_LEFT:
                    self.ship.moving_left = True
                    
            elif event.type == pygame.KEYUP:
                if event.key == pygame.K_RIGHT:
                    self.ship.moving_right = False
                if event.key == pygame.K_LEFT:
                    self.ship.moving_left = False
                
                
    def _update_screen(self):
        """Actualiza las imágenes de la pantalla y cambia a la pantalla nueva"""
         # Redibuja la pantalla en cada paso por el bucle
        self.screen.fill(self.settings.bg_color)
        self.ship.blitme()
        
        # Hace visible la última pantalla dibujada
        pygame.display.flip()
            
if __name__ == '__main__':
    #Hace una instancia del juego y lo ejecuta
    ai = AlienInvasion()
    ai.run_game()