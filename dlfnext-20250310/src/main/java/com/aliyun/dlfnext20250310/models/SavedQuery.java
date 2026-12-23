// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class SavedQuery extends TeaModel {
    /**
     * <p>归属文件夹 ID，首期仅支持空字符串，表示根目录。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("categoryId")
    public String categoryId;

    /**
     * <p>创建时间，Unix epoch 毫秒，由服务端生成，创建后不变。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>创建者阿里云 UID，由服务端从认证身份取得，创建后不变。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>默认 Catalog 名称，沿用 SubmitQuery；非 null 时为 1–128 个 Unicode 字符，不能全为空白，原样保存。更新时改变 Catalog 须同时提交 defaultDatabase 或 null。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("defaultCatalog")
    public String defaultCatalog;

    /**
     * <p>默认 Database 名称；非 null 时为 1–128 个 Unicode 字符，不能全为空白。defaultCatalog 为 null 时必须为 null。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("defaultDatabase")
    public String defaultDatabase;

    /**
     * <p>脚本 ID，格式为 sq_ 加 32 位小写十六进制 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>脚本名称；去除两端空白后为 1–128 个 Unicode 字符，不能含控制字符，允许重名。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>DLF 查询资源；提交时必须同时提供 provider、spec。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("resource")
    public SavedQueryResource resource;

    /**
     * <p>SQL 原文，可为空字符串、DDL、DML、多条或未完成 SQL；最多 65536 个 UTF-8 字节。保存时不解析、不执行、不去除空白。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("sql")
    public String sql;

    /**
     * <p>脚本类型，固定为 SQL。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>最后修改时间，Unix epoch 毫秒，由服务端生成。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>最后修改者阿里云 UID，由服务端从认证身份取得。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    /**
     * <p>脚本版本；创建为 1，每次成功更新递增。更新请求携带最近读取或上次更新返回的版本。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("version")
    public Long version;

    public static SavedQuery build(java.util.Map<String, ?> map) throws Exception {
        SavedQuery self = new SavedQuery();
        return TeaModel.build(map, self);
    }

    public SavedQuery setCategoryId(String categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public String getCategoryId() {
        return this.categoryId;
    }

    public SavedQuery setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public SavedQuery setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public SavedQuery setDefaultCatalog(String defaultCatalog) {
        this.defaultCatalog = defaultCatalog;
        return this;
    }
    public String getDefaultCatalog() {
        return this.defaultCatalog;
    }

    public SavedQuery setDefaultDatabase(String defaultDatabase) {
        this.defaultDatabase = defaultDatabase;
        return this;
    }
    public String getDefaultDatabase() {
        return this.defaultDatabase;
    }

    public SavedQuery setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public SavedQuery setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SavedQuery setResource(SavedQueryResource resource) {
        this.resource = resource;
        return this;
    }
    public SavedQueryResource getResource() {
        return this.resource;
    }

    public SavedQuery setSql(String sql) {
        this.sql = sql;
        return this;
    }
    public String getSql() {
        return this.sql;
    }

    public SavedQuery setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public SavedQuery setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public SavedQuery setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    public SavedQuery setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

}
