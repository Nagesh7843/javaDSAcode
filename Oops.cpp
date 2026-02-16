#include<iostream>
#include<string>

using namespace std;

class books{
    public :
        string name ;
        float price;
        string author;

        books(string n , float p, string a){
            name = n;
            price = p;
            author = a;

        }

};

class lab{
    public:
        books b;
};

int main (){
    books b1("Rich Dad Poor Dad" , 100 , "robert kiyosaki");
    cout<<b1.name<<endl;
    books b2("100 million doller" , 200 , "soham khot");
    cout<<b2.name<<endl;
    books b3("harry potter" , 800 , "j.k.rowling");
    cout<<b3.name<<endl;
    lab l1;
    l1.b = b1;
    l1.b = b2;
    l1.b = b3;
    cout<<l1.b.author<<endl;
   lab arr[3];
    arr[0].b = b1;
    arr[1].b = b2;
    arr[2].b = b3;
    
    for(int i=0 ; i<3 ; i++){
        cout<<arr[i].b.name<<endl;
    }
}