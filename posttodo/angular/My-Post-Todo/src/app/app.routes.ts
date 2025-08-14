import { Routes } from '@angular/router';
import { LoginComponent } from './forms/login/login.component';
import { AddpostComponent } from './postpages/addpost/addpost.component';
import { ViewpostComponent } from './postpages/viewpost/viewpost.component';
import { NavbarComponent } from './navbar/navbar.component';
import { DashboardComponent } from './dashboard/dashboard.component';

export const routes: Routes = [
    {path:"", redirectTo:"register", pathMatch:"full"},
    {path:"login", component:LoginComponent},

    {path:"", component:NavbarComponent,
        children:[
            {path:"dashboard", component:DashboardComponent},
            {path:"addpost", component:AddpostComponent},
            {path:"viewpost", component:ViewpostComponent}
        ]
    },
];
