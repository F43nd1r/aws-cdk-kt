package com.faendir.awscdkkt.generated

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Any
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.TagManager
import software.amazon.awscdk.TagType

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTagManager(
  tagType: TagType,
  resourceTypeName: String,
  initializer: @AwsCdkDsl TagManager.Builder.() -> Unit = {},
): TagManager = TagManager.Builder.create(tagType, resourceTypeName).apply(initializer).build()

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTagManager(
  tagType: TagType,
  resourceTypeName: String,
  initialTags: Any,
  initializer: @AwsCdkDsl TagManager.Builder.() -> Unit = {},
): TagManager = TagManager.Builder.create(tagType, resourceTypeName, initialTags).apply(initializer).build()
