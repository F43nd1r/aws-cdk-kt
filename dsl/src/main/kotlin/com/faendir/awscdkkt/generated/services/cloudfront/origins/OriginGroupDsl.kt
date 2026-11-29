package com.faendir.awscdkkt.generated.services.cloudfront.origins

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.origins.OriginGroup

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildOriginGroup(initializer: @AwsCdkDsl OriginGroup.Builder.() -> Unit = {}): OriginGroup = OriginGroup.Builder.create().apply(initializer).build()
