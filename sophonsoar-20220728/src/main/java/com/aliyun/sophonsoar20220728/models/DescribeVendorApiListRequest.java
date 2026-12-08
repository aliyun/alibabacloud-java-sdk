// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sophonsoar20220728.models;

import com.aliyun.tea.*;

public class DescribeVendorApiListRequest extends TeaModel {
    /**
     * <p>The name of the Alibaba Cloud product API. Fuzzy search is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>AddAssetCleanConfig</p>
     */
    @NameInMap("ApiName")
    public String apiName;

    /**
     * <p>The keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>Create</p>
     */
    @NameInMap("KeyWord")
    public String keyWord;

    /**
     * <p>The page number of the current page. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The product code of the vendor. Valid values:</p>
     * <ul>
     * <li><strong>waf</strong>: Web Application Firewall (WAF).</li>
     * <li><strong>cfw</strong>: Cloud Firewall.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>waf</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>The vendor code. Valid values:</p>
     * <ul>
     * <li><strong>Tencent</strong>: Tencent.</li>
     * <li><strong>HUAWEICLOUD:</strong> Huawei.</li>
     * <li><strong>Azure</strong>: Microsoft Azure.</li>
     * <li><strong>AWS</strong>: Amazon Web Services.</li>
     * <li><strong>Chaitin</strong>: Chaitin.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Azure</p>
     */
    @NameInMap("VendorCode")
    public String vendorCode;

    public static DescribeVendorApiListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVendorApiListRequest self = new DescribeVendorApiListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVendorApiListRequest setApiName(String apiName) {
        this.apiName = apiName;
        return this;
    }
    public String getApiName() {
        return this.apiName;
    }

    public DescribeVendorApiListRequest setKeyWord(String keyWord) {
        this.keyWord = keyWord;
        return this;
    }
    public String getKeyWord() {
        return this.keyWord;
    }

    public DescribeVendorApiListRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeVendorApiListRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeVendorApiListRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public DescribeVendorApiListRequest setVendorCode(String vendorCode) {
        this.vendorCode = vendorCode;
        return this;
    }
    public String getVendorCode() {
        return this.vendorCode;
    }

}
