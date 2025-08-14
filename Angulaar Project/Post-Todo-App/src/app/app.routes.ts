import { Routes } from '@angular/router';
import { LoginComponent } from './login/login.component';
import { RegisterComponent } from './register/register.component';
import { LayoutComponent } from './layout/layout.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { AddpostComponent } from './addpost/addpost.component';
import { ViewpostComponent } from './viewpost/viewpost.component';


export const routes: Routes = [
    {path:"",redirectTo:"register", pathMatch:"full"},
    {path:"login", component:LoginComponent},
    {path:"register", component:RegisterComponent},

    {path:"", component:LayoutComponent,
        children:[
            {path:"dashboard", component:DashboardComponent},
            {path:"addpost", component:AddpostComponent},
            {path:"viewpost", component:ViewpostComponent}
        ]
    }
];
