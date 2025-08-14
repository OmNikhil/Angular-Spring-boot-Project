import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-upload-post',
  imports: [FormsModule],
  templateUrl: './upload-post.component.html',
  styleUrl: './upload-post.component.css'
})
export class UploadPostComponent {
  
  url="http://localhost:8080/"
  constructor(public http:HttpClient) {}
  
  selectedFile: any=[];

  onFileSelected(event: any) {
    this.selectedFile=event.target.files[0];
  }


  onUpload(imageForm:any){
    let forms = imageForm.value;
    
    let formdata = new  FormData();
    formdata.append("imageUrl",this.selectedFile);
    formdata.append("description", forms.description);
    
    let userId:any  = sessionStorage.getItem("myid");
    formdata.append("userId", userId);

    this.http.post(this.url+"addPosts", formdata).subscribe({
      next:(resp:any)=>{
        
        console.log('Upload successful:', resp);
        alert('Image uploaded successfully!');

         console.log(resp.id);
        sessionStorage.setItem("mypid",resp.id)
        console.log("giojdrioh0dssvsv", sessionStorage.getItem("mypid"));
      },
      error:(err:any)=>{
        console.log('Upload faild:',err);
        alert("Upload failed");
        
      }
    });
  }
}
