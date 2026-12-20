package com.dukaaniq.backend.controller;
import com.dukaaniq.backend.entity.*; import com.dukaaniq.backend.repository.*;
import org.springframework.web.bind.annotation.*; import java.math.BigDecimal; import java.time.Month; import java.util.*; import java.util.stream.Collectors;
@RestController @RequestMapping("/api/analytics") public class AnalyticsController {
 private final SaleRepository sales; private final ProductRepository products;
 public AnalyticsController(SaleRepository s,ProductRepository p){sales=s;products=p;}
 @GetMapping("/overview") public Map<String,Object> overview(){
  List<Sale> all=sales.findAll(); BigDecimal revenue=all.stream().filter(s->"COMPLETED".equals(s.status)).map(s->s.total).filter(Objects::nonNull).reduce(BigDecimal.ZERO,BigDecimal::add);
  long count=all.stream().filter(s->"COMPLETED".equals(s.status)).count(); BigDecimal average=count==0?BigDecimal.ZERO:revenue.divide(BigDecimal.valueOf(count),2,java.math.RoundingMode.HALF_UP);
  Map<String,Object> result=new LinkedHashMap<>(); result.put("totalRevenue",revenue);result.put("totalSales",count);result.put("averageSale",average);result.put("totalProducts",products.count());
  result.put("lowStockProducts",products.findAll().stream().filter(p->p.stockQuantity<=p.minStockQuantity).count()); return result;
 }
 @GetMapping("/monthly-sales") public List<Map<String,Object>> monthly(){
  Map<Integer,BigDecimal> totals=new TreeMap<>(); for(Sale s:sales.findAll()) if(s.createdAt!=null&&"COMPLETED".equals(s.status)) totals.merge(s.createdAt.getMonthValue(),s.total,BigDecimal::add);
  List<Map<String,Object>> result=new ArrayList<>(); for(int m=1;m<=12;m++){Map<String,Object> row=new LinkedHashMap<>();row.put("month",Month.of(m).name().substring(0,3));row.put("sales",totals.getOrDefault(m,BigDecimal.ZERO));result.add(row);} return result;
 }
 @GetMapping("/top-products") public List<Map<String,Object>> topProducts(){
  Map<String,Integer> quantities=new HashMap<>(); Map<String,BigDecimal> revenue=new HashMap<>();
  for(Sale s:sales.findAll())for(SaleItem i:s.items){quantities.merge(i.productName,i.quantity,Integer::sum);revenue.merge(i.productName,i.lineTotal,BigDecimal::add);}
  return quantities.keySet().stream().sorted((a,b)->quantities.get(b)-quantities.get(a)).limit(5).map(n->{Map<String,Object> r=new LinkedHashMap<>();r.put("productName",n);r.put("quantitySold",quantities.get(n));r.put("revenue",revenue.get(n));return r;}).toList();
 }
}
