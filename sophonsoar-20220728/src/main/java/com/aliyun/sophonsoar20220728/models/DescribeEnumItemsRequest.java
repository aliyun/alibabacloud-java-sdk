// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class DescribeEnumItemsRequest extends TeaModel {
    /**
     * <p>The type of the enumeration value. Valid values:</p>
     * <ul>
     * <li><strong>process</strong>: the enumeration for handling scenarios.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>process</p>
     */
    @NameInMap("EnumType")
    public String enumType;

    /**
     * <p>The language of the request and response messages. Valid values:</p>
     * <ul>
     * <li><strong>zh_cn</strong>: Simplified Chinese. This is the default value.</li>
     * <li><strong>en_us</strong>: English (US).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static DescribeEnumItemsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeEnumItemsRequest self = new DescribeEnumItemsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeEnumItemsRequest setEnumType(String enumType) {
        this.enumType = enumType;
        return this;
    }
    public String getEnumType() {
        return this.enumType;
    }

    public DescribeEnumItemsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
