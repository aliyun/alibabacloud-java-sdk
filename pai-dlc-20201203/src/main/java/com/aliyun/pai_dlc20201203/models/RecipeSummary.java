// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RecipeSummary extends TeaModel {
    /**
     * <p>算法标签列表</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;grpo&quot;]</p>
     */
    @NameInMap("AlgorithmLabel")
    public java.util.List<String> algorithmLabel;

    /**
     * <p>创建者用户 ID，用于审计及 Owner=mine 过滤，不作为权限依据。</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("Creator")
    public String creator;

    /**
     * <p>Recipe 描述</p>
     * 
     * <strong>example:</strong>
     * <p>GRPO training recipe for Qwen2.5-7B-Instruct</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>创建时间（UTC RFC 3339）</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-08T07:00:00Z</p>
     */
    @NameInMap("GmtCreateTime")
    public String gmtCreateTime;

    /**
     * <p>修改时间（UTC RFC 3339）</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-08T09:30:00Z</p>
     */
    @NameInMap("GmtModifyTime")
    public String gmtModifyTime;

    /**
     * <p>模型默认标记；列表可同时返回当前工作空间默认和公共官方默认。作业解析先使用当前工作空间默认，无匹配项再回退公共官方默认；所有读取仍须通过当前操作空间的 RAM 鉴权，其他空空间记录不因默认标记而公开。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IsDefaultRecipe")
    public Boolean isDefaultRecipe;

    /**
     * <p>所属模型名</p>
     * 
     * <strong>example:</strong>
     * <p>qwen</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>Recipe 名称</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-grpo</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>由 Source 推导（preset→platform，custom→user）。只有 Source=preset、OwnerType=platform 且持久化 WorkspaceId 为空共同满足时才是公共官方预置；OwnerType 或空空间单独出现都不足以公开记录。</p>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("OwnerType")
    public String ownerType;

    /**
     * <p>Recipe ID（恒返回）</p>
     * 
     * <strong>example:</strong>
     * <p>recipe-20260908-qwen-grpo</p>
     */
    @NameInMap("RecipeId")
    public String recipeId;

    /**
     * <p>Recipe 类型元素列表，取值 train / eval；[&quot;train&quot;] 训练、[&quot;eval&quot;] 独立评测、[&quot;train&quot;,&quot;eval&quot;] 两者兼具</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;train&quot;]</p>
     */
    @NameInMap("RecipeType")
    public java.util.List<String> recipeType;

    /**
     * <p>来源，取值：preset（平台预置）/ custom（用户创建）</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>持久化归属空间：custom 返回实际工作空间，公共官方预置返回空字符串。公共官方预置须同时满足 Source=preset、OwnerType=platform、WorkspaceId 为空；其他空空间记录不会公开。访问官方项时使用当前请求空间的 RAM 权限。</p>
     * 
     * <strong>example:</strong>
     * <p>ws-20210126170216-mtl37ge7gkvdz</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static RecipeSummary build(java.util.Map<String, ?> map) throws Exception {
        RecipeSummary self = new RecipeSummary();
        return TeaModel.build(map, self);
    }

    public RecipeSummary setAlgorithmLabel(java.util.List<String> algorithmLabel) {
        this.algorithmLabel = algorithmLabel;
        return this;
    }
    public java.util.List<String> getAlgorithmLabel() {
        return this.algorithmLabel;
    }

    public RecipeSummary setCreator(String creator) {
        this.creator = creator;
        return this;
    }
    public String getCreator() {
        return this.creator;
    }

    public RecipeSummary setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public RecipeSummary setGmtCreateTime(String gmtCreateTime) {
        this.gmtCreateTime = gmtCreateTime;
        return this;
    }
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    public RecipeSummary setGmtModifyTime(String gmtModifyTime) {
        this.gmtModifyTime = gmtModifyTime;
        return this;
    }
    public String getGmtModifyTime() {
        return this.gmtModifyTime;
    }

    public RecipeSummary setIsDefaultRecipe(Boolean isDefaultRecipe) {
        this.isDefaultRecipe = isDefaultRecipe;
        return this;
    }
    public Boolean getIsDefaultRecipe() {
        return this.isDefaultRecipe;
    }

    public RecipeSummary setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public RecipeSummary setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public RecipeSummary setOwnerType(String ownerType) {
        this.ownerType = ownerType;
        return this;
    }
    public String getOwnerType() {
        return this.ownerType;
    }

    public RecipeSummary setRecipeId(String recipeId) {
        this.recipeId = recipeId;
        return this;
    }
    public String getRecipeId() {
        return this.recipeId;
    }

    public RecipeSummary setRecipeType(java.util.List<String> recipeType) {
        this.recipeType = recipeType;
        return this;
    }
    public java.util.List<String> getRecipeType() {
        return this.recipeType;
    }

    public RecipeSummary setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public RecipeSummary setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
