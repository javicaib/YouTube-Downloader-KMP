package com.javi.credits_packages.exceptions

import com.javi.credits_packages.models.CreditPackageCode

class CreditPackageNotExistsException(creditPackageCode: CreditPackageCode) :
    Exception("Credit package not found whit code $creditPackageCode") {
}