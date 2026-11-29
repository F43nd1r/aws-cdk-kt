package com.faendir.awscdkkt.generated.customresources

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.customresources.Provider
import software.amazon.awscdk.customresources.ProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.provider(
  id: String,
  props: ProviderProps,
  initializer: @AwsCdkDsl Provider.() -> Unit = {},
): Provider = Provider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildProvider(id: String, initializer: @AwsCdkDsl Provider.Builder.() -> Unit = {}): Provider = Provider.Builder.create(this, id).apply(initializer).build()
