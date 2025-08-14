import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';

@Component({
  selector: 'app-viewpost',
  imports: [CommonModule],
  templateUrl: './viewpost.component.html',
  styleUrl: './viewpost.component.css'
})
export class ViewpostComponent {
  
  postList: any[] = [];
  imgServerUrl = 'http://localhost:8080/images/';
  url = 'http://localhost:8080/';

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.fetchPosts();
  }

  fetchPosts() {
    this.http.get(this.url + 'getPosts').subscribe({
      next: (resp: any) => {
        this.postList = resp;
        for (let post of this.postList) {
          post.imageUrl = `${this.imgServerUrl}${post.imageUrl}`;
        }
      },
      error: (err) => {
        console.error('Error fetching posts:', err);
      }
    });
  }

  likePost(postId: any) {
    let userId:any = sessionStorage.getItem("myid");
    const likePayload = {
      likeId: `${postId}`, 
      postId: postId,
      userId: `${userId}` 
    };

    //  let forms = postId.value;
    
    // let formdata = new  FormData();
    // formdata.append("likeId", forms.likeId);
    // formdata.append("postId", forms.postId);
    // let userId:any = sessionStorage.getItem("myid");
    // formdata.append("userId", forms.userId);
    

    this.http.post(this.url + 'addLikes',likePayload ).subscribe({
      next: () => {
        let post = this.postList.find(p => p.id == postId);
        if (post) {
          post.likes = (post.likes || 0) + 1;
        }
      },
      error: (err) => {
        console.error('Error liking post:', err);
      }
    });
  }



}
