package com.cjmall.utiles.controller;

//import com.xunqi.common.es.SkuEsModel;
//import com.xunqi.common.exception.BizCodeEnum;
//import com.xunqi.common.utils.R;
//import com.xunqi.gulimall.search.service.ProductSaveService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @description TODO
 * @author cj180
 * @date 2024年5月6日 14:15
 */
@Slf4j
@RequestMapping(value = "/search/save")
@RestController
public class EsSaveController {

//    @Autowired
//    private ProductSaveService productSaveService;


    /**
     * 上架商品
     * @param skuEsModels
     * @return
     */
//    @PostMapping(value = "/product")
//    public R productStatusUp(@RequestBody List<SkuEsModel> skuEsModels) {
//
//        boolean status=false;
//        try {
//            status = productSaveService.productStatusUp(skuEsModels);
//        } catch (IOException e) {
//            //log.error("商品上架错误{}",e);
//
//            return R.error(BizCodeEnum.PRODUCT_UP_EXCEPTION);
//        }
//
//        if(status){
//            return R.error(BizCodeEnum.PRODUCT_UP_EXCEPTION);
//        }else {
//            return R.ok();
//        }
//
//    }


}
