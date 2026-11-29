package com.faendir.awscdkkt.generated.services.stepfunctions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.ItemBatcher

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildItemBatcher(initializer: @AwsCdkDsl ItemBatcher.Builder.() -> Unit = {}): ItemBatcher = ItemBatcher.Builder.create().apply(initializer).build()
