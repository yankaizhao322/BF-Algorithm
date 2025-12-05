import java.util.LinkedList;

public class Memory{     //内存大小

    private int size; //最小剩余分区大小

    private static final int MIN_SIZE = 2;   //内存分区
    private LinkedList<Partition> zones;     //上次分配的空闲区位置
    private int pointer;           // 分区节点类
    
    class Partition{    //分区
         
        private int size;// 分区大小          
        private int head;//分区始址
        private boolean isFree; //空闲状态
 
        public Partition(int head, int size) {
            this.head = head;
            this.size = size;
            this.isFree = true;
        }
    }


    public Memory(){         //默认内存大小512K
        this.size = 512;
        this.pointer = 0;
        this.zones = new LinkedList<>();
        zones.add(new Partition(0, size));
    }
    public void Memory(int size) {  //自定义内存大小
        this.size = size;
        this.pointer = 0;
        this.zones = new LinkedList<>();
        zones.add(new Partition(0, size));
    }


    //BF算法分配内存
    public void bestFit(int size){
        int flag = -1;
        int min = this.size;   
        for (pointer = 0; pointer < zones.size(); pointer++){   //遍历内存状态表寻找被分配的区分
        	Partition tmp = zones.get(pointer);               
            if (tmp.isFree && (tmp.size > size)){  //分区空闲并且分区大小大于请求分配内存的大小
                if (min > tmp.size - size){      
                    min = tmp.size - size;          //空闲分区分配完之后剩余的内存大小
                    flag = pointer;              //空闲分区号
                }
            }
        }
        if (flag == -1){
            System.out.println("无可用内存空间!");    
        }else {
            doAllocation(size, flag, zones.get(flag));    // 调用doAllocation函数，开始分配，修改内存状态表
        }
    }

   

    //开始分配
    private void doAllocation(int size, int location, Partition tmp) {
    	
        if (tmp.size - size <= MIN_SIZE){
            tmp.isFree = false;  //剩余的内存大小比最小分区MIN_SIZE小，则全部都分配给前一个进程，没有新的空闲分区
        } else {
        	Partition split = new Partition(tmp.head + size, tmp.size - size);  
            //新建空闲分区，该分区起始地址是前一个的起始地址加上该次分配的大小，分区大小就是分配完剩余的大小
            zones.add(location + 1, split);   //加入表里，分区号为当前位置加1，
            tmp.size = size;     //修改已经被分配的分区大小和空闲状态
            tmp.isFree = false;   
        }
        System.out.println("成功分配了 " + size + "KB 内存!");
    }

    

    public void collection(int id){//内存回收
        if (id >= zones.size()){           //回收的分区大于等于内存状态表中的序号，不存在
            System.out.println("无此分区编号!");
            return;
        }
        Partition tmp = zones.get(id);     //从表中读取该编号数据
        int size = tmp.size;            //要回收分区的内存大小
        if (tmp.isFree) {     //查看分区状态，如果是空闲分区则无法回收
            System.out.println("指定分区未被分配, 无需回收");
            return;
        }
      
        if (id < zones.size() - 1 && zones.get(id + 1).isFree){  //如果回收的分区后一个是空闲的就和后一个合并，向下合并
        	Partition next = zones.get(id + 1);       //读取后一个分区数据
            tmp.size += next.size;             //将回收的分区大小加上后一个的分区大小
            zones.remove(next);             // 将后一个分区从状态表中删除，完成合并
        }
        
      
        if (id > 0 && zones.get(id - 1).isFree){  //回收的分区要是前一个是空闲就和前分区合并，向上合并
        	Partition previous = zones.get(id - 1);   //读取前一个分区数据
            previous.size += tmp.size;       //将前一个的分区大小加上回收的分区大小
            zones.remove(id);        // 将回收的分区从状态表中删除，完成合并
            id--;     //此时该分区已经和前一个空闲分区合并，编号就是前一个分区的编号，是id-1
        }
        zones.get(id).isFree = true;        //将分区设置为空闲状态
        System.out.println("内存回收成功, 本次回收了 " + size + "KB 空间!");
    }

 //查看分区情况
    public void showPartition(){
    	
    	System.out.println("----------------------------------------------------");    
        System.out.println("   "+"分区编号" + "      " + "分区始址 "+ "      " +  "分区大小" + "      " + "空闲状态");
        for (int i = 0; i < zones.size(); i++){
        	Partition tmp = zones.get(i);
            System.out.println("      "+i + "           " + tmp.head + "             " +  tmp.size + "        " + tmp.isFree);
            System.out.println("----------------------------------------------------");      
        }   
    
    }
}

