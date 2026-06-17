class Login<T>{
    private T name;
    private T password;

    public Login(T name, T password){
        this.name = name;
        this.password = password;
    }

    public void setName(T name){
        this.name = name;
    }
    public T getName(){
        return name;
    }

    public void setPassword(T password){
        this.password = password;
    }
    public T getPassword(){
        return password;
    }
}