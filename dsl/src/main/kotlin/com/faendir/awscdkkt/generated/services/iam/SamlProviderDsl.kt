package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.SamlProvider
import software.amazon.awscdk.services.iam.SamlProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.samlProvider(
  id: String,
  props: SamlProviderProps,
  initializer: @AwsCdkDsl SamlProvider.() -> Unit = {},
): SamlProvider = SamlProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildSamlProvider(id: String, initializer: @AwsCdkDsl SamlProvider.Builder.() -> Unit = {}): SamlProvider = SamlProvider.Builder.create(this, id).apply(initializer).build()
