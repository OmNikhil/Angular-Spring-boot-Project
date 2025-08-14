import { Routes } from '@angular/router';
import { HomeComponent } from './Guest/home/home.component';
import { LoginComponent } from './Guest/login/login.component';
import { SignupComponent } from './Guest/signup/signup.component';
import { DashboardComponent } from './User/dashboard/dashboard.component';
import { UploadPostComponent } from './User/upload-post/upload-post.component';
import { ViewpostComponent } from './User/viewpost/viewpost.component';


export const routes: Routes = [
    { path: '', redirectTo: 'Guest/login', pathMatch: 'full' },

    { path: 'Guest/home', component: HomeComponent },
    { path: 'Guest/login', component: LoginComponent },
    { path: 'Guest/signup', component: SignupComponent },

    {
        path: 'User/dashboard',
        component: DashboardComponent,
        children: [
            { path: 'upload-post', component: UploadPostComponent },
            { path: 'viewpost', component: ViewpostComponent },
        ]
    },

];
