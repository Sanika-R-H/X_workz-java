class Doctor{

static void treat(String name,String symptom){
if(name!=null && symptom!=null){
System.out.println("Doctor is treating "+name+" for "+symptom);
}
else{
System.out.println("Doctor cannot treat");
}
}
}