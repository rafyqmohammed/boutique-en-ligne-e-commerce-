import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  email: string = '';
  password: string = '';
  rememberMe: boolean = false;
  showPassword: boolean = false;
  
  // État de validation
  emailError: string = '';
  passwordError: string = '';
  isLoading: boolean = false;

  constructor(private router: Router) {}

  togglePasswordVisibility(): void {
    this.showPassword = !this.showPassword;
  }

  validateEmail(): boolean {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!this.email) {
      this.emailError = 'L\'email est requis';
      return false;
    }
    if (!emailRegex.test(this.email)) {
      this.emailError = 'Email invalide';
      return false;
    }
    this.emailError = '';
    return true;
  }

  validatePassword(): boolean {
    if (!this.password) {
      this.passwordError = 'Le mot de passe est requis';
      return false;
    }
    if (this.password.length < 6) {
      this.passwordError = 'Le mot de passe doit contenir au moins 6 caractères';
      return false;
    }
    this.passwordError = '';
    return true;
  }

  onEmailBlur(): void {
    if (this.email) {
      this.validateEmail();
    }
  }

  onPasswordBlur(): void {
    if (this.password) {
      this.validatePassword();
    }
  }

  onSubmit(): void {
    // Réinitialiser les erreurs
    this.emailError = '';
    this.passwordError = '';

    // Valider les champs
    const emailValid = this.validateEmail();
    const passwordValid = this.validatePassword();

    if (emailValid && passwordValid) {
      this.isLoading = true;
      
      // Simulation d'une requête de connexion
      console.log('Connexion avec:', {
        email: this.email,
        password: this.password,
        rememberMe: this.rememberMe
      });

      // Simuler un délai de connexion
      setTimeout(() => {
        this.isLoading = false;
        // Rediriger vers la page d'accueil après la connexion
        this.router.navigate(['/']);
      }, 1500);
    }
  }

  loginWithGoogle(): void {
    console.log('Connexion avec Google');
    // Implémenter la logique OAuth Google ici
  }

  loginWithGithub(): void {
    console.log('Connexion avec GitHub');
    // Implémenter la logique OAuth GitHub ici
  }
}
