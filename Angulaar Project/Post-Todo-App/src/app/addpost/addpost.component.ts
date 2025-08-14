import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-addpost',
  imports: [FormsModule],
  templateUrl: './addpost.component.html',
  styleUrl: './addpost.component.css'
})
export class AddpostComponent {
  title: string = '';
  description: string = '';
  imageUrl: string = '';

  PostList : any = [];

  url="http://localhost:8080/"
  constructor (public router:Router, public http:HttpClient){

    this.get();
  }
  onFileSelected(event: any) {
    const file = event.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = () => {
        this.imageUrl = reader.result as string;
      };
      reader.readAsDataURL(file);
    }
  }

  get(){
    this.http.get(this.url+"getPost").subscribe({
      next:(res:any)=>{
        this.PostList=res;
      },
      error: (err)=>{
        console.error("get error: ",err);
        
      }

    });
  }

  onSubmit(postForm:any){
    
    this.http.post(this.url+"addPost",{
      title:this.title,
      description:this.description,
      imageUrl:this.imageUrl
    }).subscribe({
      next:(res:any)=>{
        this.router.navigate(['/viewpost']),{
          state:{
            post:{
              title:this.title,
              description:this.description,
              imageUrl:this.imageUrl
            }
          }
        }
        postForm=res;
        
      },
      error:(err)=>{
        console.error("post error: ", err);
        
      }
    });
  }
}
