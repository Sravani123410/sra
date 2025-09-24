import java.util.*;
public class Main
{
public static void main(String args[])
{
int rev[]={11,12,13,14,15,16};

int l=0;
int r=rev.length-1;
if(l<r)
{

int temp=rev[l];
rev[l]=rev[r];
rev[r]=temp;
l++;
r--;
for(int i=0;i<rev.length;i++)
{
System.out.println(rev[i]);
}
}
}
}