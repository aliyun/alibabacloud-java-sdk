// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class UpdateDomainToDomainGroupRequest extends TeaModel {
    /**
     * <p>The source of the domain names. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Custom input.</li>
     * <li><strong>2</strong>: File upload.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DataSource")
    public Integer dataSource;

    /**
     * <p>The ID of the domain name group. You can call the <a href="https://help.aliyun.com/document_detail/69362.html">QueryDomainGroupList</a> operation to query the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("DomainGroupId")
    public Long domainGroupId;

    /**
     * <p>The custom domain names. This parameter is required when the domain name source is custom input.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public java.util.List<String> domainName;

    /**
     * <p>The <strong>xls</strong> or <strong>xlsx</strong> file with Base64 encoding. This parameter is required when the domain name source is a file. The file must contain one domain name per line. The maximum size of a single uploaded file is <strong>2 MB</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>dGVzdA==</p>
     */
    @NameInMap("FileToUpload")
    public String fileToUpload;

    /**
     * <p>The language of the error message returned by the API operation. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * <p>Default value: <strong>en</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>Specifies whether to replace the domain names in the current group. Valid values:</p>
     * <ul>
     * <li><strong>false</strong>: Adds domain names to the group.</li>
     * <li><strong>true</strong>: Replaces the existing domain names in the group.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Replace")
    public Boolean replace;

    /**
     * <p>The IP address of the user. You can set this parameter to <strong>127.0.0.1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("UserClientIp")
    public String userClientIp;

    public static UpdateDomainToDomainGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDomainToDomainGroupRequest self = new UpdateDomainToDomainGroupRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDomainToDomainGroupRequest setDataSource(Integer dataSource) {
        this.dataSource = dataSource;
        return this;
    }
    public Integer getDataSource() {
        return this.dataSource;
    }

    public UpdateDomainToDomainGroupRequest setDomainGroupId(Long domainGroupId) {
        this.domainGroupId = domainGroupId;
        return this;
    }
    public Long getDomainGroupId() {
        return this.domainGroupId;
    }

    public UpdateDomainToDomainGroupRequest setDomainName(java.util.List<String> domainName) {
        this.domainName = domainName;
        return this;
    }
    public java.util.List<String> getDomainName() {
        return this.domainName;
    }

    public UpdateDomainToDomainGroupRequest setFileToUpload(String fileToUpload) {
        this.fileToUpload = fileToUpload;
        return this;
    }
    public String getFileToUpload() {
        return this.fileToUpload;
    }

    public UpdateDomainToDomainGroupRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateDomainToDomainGroupRequest setReplace(Boolean replace) {
        this.replace = replace;
        return this;
    }
    public Boolean getReplace() {
        return this.replace;
    }

    public UpdateDomainToDomainGroupRequest setUserClientIp(String userClientIp) {
        this.userClientIp = userClientIp;
        return this;
    }
    public String getUserClientIp() {
        return this.userClientIp;
    }

}
