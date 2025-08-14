import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component } from '@angular/core';

@Component({
  selector: 'app-viewpost',
  imports: [],
  templateUrl: './viewpost.component.html',
  styleUrl: './viewpost.component.css'
})
export class ViewpostComponent {

  url="http://localhost:8080/";

  constructor(public http:HttpClient){
    this.submit();
  }

  imgServerUrl = "http://localhost:8080/images/"

  postList :any [] = [];
  submit(){
    this.http.get(this.url+"viewPost").subscribe({
      next:(res:any)=>{
        this.postList=res;
        for (let i in this.postList){
          this.postList[i].imageUrl = `${this.imgServerUrl}${this.postList[i].imageUrl}`
  
          
        }
      },
      error:(err:HttpErrorResponse)=>{
        console.error("Error fetching posts", err);
      }
    });
  }

  delete(index:any){
    let item = this.postList[index];

    this.http.post(this.url+"deletes",{id:item.id}).subscribe({
      next:(res:any)=>{
        this.postList=res;
      }
    });
    
  }

}
