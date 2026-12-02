// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateCardSmsTemplateShrinkRequest extends TeaModel {
    /**
     * <p>The manufacturers to which the template is submitted. Valid values:</p>
     * <ul>
     * <li><strong>HuaWei</strong>: Huawei.</li>
     * <li><strong>XiaoMi</strong>: Xiaomi.</li>
     * <li><strong>OPPO</strong>: OPPO.</li>
     * <li><strong>VIVO</strong>: VIVO.</li>
     * <li><strong>MEIZU</strong>: Meizu.</li>
     * <li><strong>HONOR</strong>: Honor.</li>
     * </ul>
     * <blockquote>
     * <p>If this parameter is not specified, the system automatically matches the mobile phone manufacturers that support the template.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;HuaWei&quot;,&quot;XiaoMi&quot;]</p>
     */
    @NameInMap("Factorys")
    public String factorys;

    /**
     * <p>The description of the uploaded template.</p>
     * 
     * <strong>example:</strong>
     * <p>Image-text template.</p>
     */
    @NameInMap("Memo")
    public String memo;

    /**
     * <p>The content of the card SMS template.</p>
     * <blockquote>
     * <ul>
     * <li>For descriptions of fields such as Template, ExtendInfo, TemplateContent, TmpCard, and Action, see <a href="https://help.aliyun.com/document_detail/434929.html">Card SMS template parameter field descriptions</a>.</li>
     * <li>The content structure varies depending on the type of card SMS template. For more information, see <a href="https://help.aliyun.com/document_detail/435361.html">Card SMS template examples</a>.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *        &quot;extendInfo&quot;:{
     *               &quot;scene&quot;:&quot;HMOVM image-text&quot;,
     *               &quot;purpose&quot;:&quot;2&quot;,
     *               &quot;userExt&quot;:{
     *                      &quot;outId&quot;:&quot;1234554321&quot;
     *               }
     *        },
     *        &quot;templateContent&quot;:{
     *               &quot;pages&quot;:[
     *                      {
     * &quot;tmpCards&quot;:[
     *                                    {
     *                                           &quot;type&quot;:&quot;IMAGE&quot;,
     *                                           &quot;srcType&quot;:1,
     *                                           &quot;src&quot;:&quot;28755&quot;,
     *                                           &quot;actionType&quot;:&quot;OPEN_APP&quot;,
     *                                           &quot;action&quot;:{
     *                                                  &quot;target&quot;:&quot;<a href="https://s.tb.cn/c.KxzZ">https://s.tb.cn/c.KxzZ</a>&quot;,
     *                                                  &quot;merchantName&quot;:&quot;Test-Image-text template&quot;,
     *                                                  &quot;packageName&quot;:[
     *                                                         &quot;com.taobao.taobao&quot;],
     *                                                  &quot;floorUrl&quot;:&quot;<a href="https://s.tb.cn/c.KxzZ">https://s.tb.cn/c.KxzZ</a>&quot;
     *                                           },
     *                                           &quot;positionNumber&quot;:1
     *                                    },
     *                                    {
     *                                           &quot;type&quot;:&quot;TEXT&quot;,
     *                                           &quot;content&quot;:&quot;Test- BENZ AMG 2020 Test Drive Invitation&quot;,
     *                                           &quot;isTextTitle&quot;:true,
     *                                           &quot;positionNumber&quot;:2
     *                                    },
     *                                    {
     *                                           &quot;type&quot;:&quot;TEXT&quot;,
     *                                           &quot;content&quot;:&quot;Test-Mercedes-Benz, innovation and passion never die. As an automobile XXXX&quot;,
     *                                           &quot;isTextTitle&quot;:false,
     *                                           &quot;positionNumber&quot;:3
     *                                    },
     *                                    {
     *                                           &quot;type&quot;:&quot;BUTTON&quot;,
     *                                           &quot;content&quot;:&quot;Book a test drive&quot;,
     *                                           &quot;actionType&quot;:&quot;OPEN_BROWSER&quot;,
     *                                           &quot;action&quot;:{
     *                                                  &quot;target&quot;:&quot;<a href="https://www.mercedes-benz.com.cn">https://www.mercedes-benz.com.cn</a>&quot;,
     *                                                  &quot;merchantName&quot;:&quot;Test-Redirecting to Mercedes-Benz&quot;
     * },
     *                                           &quot;positionNumber&quot;:4
     *                                    }]
     *                      }]
     *        },
     *        &quot;cardSignName&quot;:&quot;Alibaba Cloud&quot;,
     *        &quot;cardType&quot;:5,
     *        &quot;companyName&quot;: &quot;Company name&quot;
     * }</p>
     */
    @NameInMap("Template")
    public String templateShrink;

    /**
     * <p>The name of the card SMS template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud image-text template.</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static CreateCardSmsTemplateShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCardSmsTemplateShrinkRequest self = new CreateCardSmsTemplateShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateCardSmsTemplateShrinkRequest setFactorys(String factorys) {
        this.factorys = factorys;
        return this;
    }
    public String getFactorys() {
        return this.factorys;
    }

    public CreateCardSmsTemplateShrinkRequest setMemo(String memo) {
        this.memo = memo;
        return this;
    }
    public String getMemo() {
        return this.memo;
    }

    public CreateCardSmsTemplateShrinkRequest setTemplateShrink(String templateShrink) {
        this.templateShrink = templateShrink;
        return this;
    }
    public String getTemplateShrink() {
        return this.templateShrink;
    }

    public CreateCardSmsTemplateShrinkRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}
